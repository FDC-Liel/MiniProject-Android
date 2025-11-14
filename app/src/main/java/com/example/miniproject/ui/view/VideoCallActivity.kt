package com.example.miniproject.ui.view


import android.Manifest
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.PermissionChecker
import com.example.miniproject.databinding.ActivityVideoCallBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import com.ntt.skyway.core.SkyWayContext
import com.ntt.skyway.core.content.Stream
import com.ntt.skyway.core.util.Logger
import com.ntt.skyway.room.Room
import com.ntt.skyway.room.member.LocalRoomMember
import com.ntt.skyway.core.content.local.LocalAudioStream
import com.ntt.skyway.core.content.local.LocalVideoStream
import com.ntt.skyway.core.content.local.source.AudioSource
import com.ntt.skyway.core.content.local.source.CameraSource
import com.ntt.skyway.room.member.RoomMember
import kotlinx.coroutines.launch
import java.util.UUID
import com.ntt.skyway.core.content.remote.RemoteVideoStream
import com.ntt.skyway.room.RoomPublication
import com.ntt.skyway.room.p2p.P2PRoom

class VideoCallActivity : AppCompatActivity() {
    private lateinit var binding: ActivityVideoCallBinding

    // SkyWayContext.Optionsの設定
    private val option = SkyWayContext.Options(
        logLevel = Logger.LogLevel.VERBOSE
    )

    // メンバの宣言
    private val appId = "2ec1a6e2-d5c8-4075-b3f4-1f46fa9e5708"
    private val secretKey = "ER+k4tIy5Mtbd3wjMjueM5Ioulq5Y7g9mh/m+RAyEck="
    private val scope = CoroutineScope(Dispatchers.IO)
    private var localRoomMember     : LocalRoomMember?  = null
    private var room                : P2PRoom?          = null
    private var localVideoStream    : LocalVideoStream? = null
    private var localAudioStream    : LocalAudioStream? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVideoCallBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initUI()

        // Request for permission
        if (ContextCompat.checkSelfPermission(
                applicationContext,
                Manifest.permission.CAMERA
            ) != PermissionChecker.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(
                applicationContext,
                Manifest.permission.RECORD_AUDIO
            ) != PermissionChecker.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.CAMERA,
                    Manifest.permission.RECORD_AUDIO
                ),
                0
            )
        }

        binding.joinButton.setOnClickListener {
            joinAndPublish()
        }
    }

    private fun initUI() {
        // 1. Create the random room name and store it in a variable
//        val roomName = UUID.randomUUID().toString()
        val roomName = intent.getStringExtra("roomName")

        // 2. Set the text of your UI element using that variable
        binding.roomName.text = roomName
    }

    private fun joinAndPublish(){
        scope.launch {
            val result = SkyWayContext.setupForDev(applicationContext, appId, secretKey, option)
            if (result) {
                Log.d("App", "Setup succeed")
            }

            // Get camera resource
            val device = CameraSource.getFrontCameras(applicationContext).first()

            // Start capturing camera video
            val cameraOption = CameraSource.CapturingOptions(800, 800)
            CameraSource.startCapturing(applicationContext, device, cameraOption)

            // Create a stream that can be rendered or published
            localVideoStream = CameraSource.createStream()

            // Get SurfaceViewRenderer and render it
            runOnUiThread {
                val localVideoRenderer = binding.localRenderer
                localVideoRenderer.setup()
                localVideoStream!!.addRenderer(localVideoRenderer)
            }

            // Start audio input
            AudioSource.start()

            // Create a stream that can be published
            localAudioStream = AudioSource.createStream()

            room = P2PRoom.findOrCreate(binding.roomName.text.toString())

            val memberInit = RoomMember.Init(name = "member_" + UUID.randomUUID())
            localRoomMember = room?.join(memberInit)

            val resultMessage = if (localRoomMember == null) "Join failed" else "Joined room"
            runOnUiThread {
                Toast.makeText(applicationContext, resultMessage, Toast.LENGTH_SHORT)
                    .show()
            }

            // 入室時に他のメンバーのStreamを購読する
            room?.publications?.forEach {
                if (it.publisher?.id == localRoomMember?.id) return@forEach
                subscribe(it)
            }

            // 誰かがStreamを公開したときに購読する
            room?.onStreamPublishedHandler = Any@{
                Log.d("room", "onStreamPublished: ${it.id}")
                if (it.publisher?.id == localRoomMember?.id) {
                    return@Any
                }
                subscribe(it)
            }

            localRoomMember?.publish(localVideoStream!!)
            localRoomMember?.publish(localAudioStream!!)
        }
    }

    // 購読(subscribe)の実装部分
    private fun subscribe(publication: RoomPublication) {
        scope.launch {
            // Publicationをsubscribeします
            val subscription = localRoomMember?.subscribe(publication)
            runOnUiThread {
                val remoteVideoRenderer = binding.remoteRenderer
                remoteVideoRenderer.setup()
                val remoteStream = subscription?.stream
                when (remoteStream?.contentType) {
                    // コンポーネントへの描画
                    Stream.ContentType.VIDEO -> (remoteStream as RemoteVideoStream).addRenderer(
                        remoteVideoRenderer
                    )
                    else -> {}
                }
            }
        }
    }
}


//private fun initUI() {
//    val roomName = intent.getStringExtra("roomName")
//    binding.roomName.text = roomName
//
//    // ✅ 3. HIDE THE OLD JOIN BUTTON and setup the new End Call button
//    binding.joinButton.visibility = View.GONE
//    binding.endCallButton.setOnClickListener {
//        endCall()
//    }
//}
//
//private fun endCall() {
//    // Prevent multiple calls
//    if (room == null) {
//        return
//    }
//
//    Log.d("App", "Ending the call and cleaning up resources.")
//
//    scope.launch {
//        // Close the room on the SkyWay server
//        room?.close()
//
//        // Release local streams
//        localVideoStream?.dispose()
//        localAudioStream?.dispose()
//
//        // Stop hardware sources
//        CameraSource.stopCapturing()
//        AudioSource.stop()
//
//        // Nullify objects to prevent reuse and help with garbage collection
//        localVideoStream = null
//        localAudioStream = null
//        localRoomMember = null
//        room = null
//
//        // Switch back to the main thread to finish the activity
//        runOnUiThread {
//            finish()
//        }
//    }
//}
//
//// ✅ 5. FIX THE LIFECYCLE MANAGEMENT
//override fun onDestroy() {
//    // We only want to clean up resources if the activity is truly finishing,
//    // either from the user pressing back or from calling finish().
//    // This prevents cleanup on simple rotations or configuration changes.
//    if (isFinishing) {
//        // Even with this check, it's safer to have endCall() be the main cleanup point.
//        // We can leave this block empty or just have a log. The endCall() function
//        // is now the definitive way to exit.
//        Log.d("App", "Activity is finishing, resources should be cleaned up by endCall().")
//    }
//    super.onDestroy()
//}