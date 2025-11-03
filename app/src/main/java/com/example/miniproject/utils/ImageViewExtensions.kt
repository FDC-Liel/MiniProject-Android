package com.example.miniproject.utils

import android.widget.ImageView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.miniproject.R

/**
 * Extension function to load images easily with Glide.
 * Automatically converts "http" to "https" for secure loading.
 */
fun ImageView.loadUrl(url: String?, placeholder: Int = R.drawable.ic_launcher_background) {
    val safeUrl = url?.replace("http://", "https://")

    Glide.with(this.context)
        .load(safeUrl)
        .placeholder(placeholder)
        .error(placeholder)
        .diskCacheStrategy(DiskCacheStrategy.ALL)
        .centerCrop()
        .into(this)
}