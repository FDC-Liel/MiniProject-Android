package com.example.miniproject.data.model

import com.google.gson.annotations.SerializedName

data class TeacherList(
    @SerializedName("teachers")
    val teachers: List<Teacher>
)

data class Teacher(
    @SerializedName("id")
    val id: Int,
    @SerializedName("teacher_child_id")
    val teacherChildId: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("name_eng")
    val nameEng: String?,
    @SerializedName("status")
    val status: Int,
    @SerializedName("coin")
    val coin: Int,
    @SerializedName("teacher_reserve_coin")
    val teacherReserveCoin: Int,
    @SerializedName("rating")
    val rating: Double?,
    @SerializedName("kids_rating")
    val kidsRating: Double?,
    @SerializedName("lessons")
    val lessons: Int,
    @SerializedName("goods")
    val goods: Int,
    @SerializedName("favorite")
    val favorite: Int?,
    @SerializedName("nationality_id")
    val nationalityId: Int?,
    @SerializedName("country_name")
    val countryName: String?,
    @SerializedName("native_speaker_flg")
    val nativeSpeakerFlg: Int,
    @SerializedName("suitable_for_children_flg")
    val suitableForChildrenFlg: Int,
    @SerializedName("callan_discount_flg")
    val callanDiscountFlg: Boolean,
    @SerializedName("beginner_teacher_flg")
    val beginnerTeacherFlg: Int,
    @SerializedName("free_talk_flg")
    val freeTalkFlg: Int,
    @SerializedName("image_main")
    val imageMain: String?,
    @SerializedName("residence_info")
    val residenceInfo: String?, // JSON string, can be parsed if needed
    @SerializedName("residence_image")
    val residenceImage: String?,
    @SerializedName("residence_name")
    val residenceName: String?,
    @SerializedName("country_info")
    val countryInfo: String?,   // JSON string, can be parsed if needed
    @SerializedName("country_image")
    val countryImage: String?,
    @SerializedName("kids_ui_country_image")
    val kidsUiCountryImage: String?,
    @SerializedName("native_now_flg")
    val nativeNowFlg: Int,
    @SerializedName("message_introduction")
    val messageIntroduction: String?,
    @SerializedName("message")
    val message: String?,
    @SerializedName("message_eng")
    val messageEng: String?,
    @SerializedName("youtube_tag")
    val youtubeTag: String?,
    @SerializedName("favorite_count")
    val favoriteCount: Int?,
    @SerializedName("coin_min")
    val coinMin: Int?,
    @SerializedName("coin_max")
    val coinMax: Int?,
    @SerializedName("avatar_type")
    val avatarType: Int?,
    @SerializedName("avatar_flg")
    val avatarFlg: Int?,
    @SerializedName("age")
    val age: Int?,
    @SerializedName("evaluation_count")
    val evaluationCount: Int?,
    @SerializedName("counseling_flg")
    val counselingFlg: Int?,
    @SerializedName("teacher_lamp_delay")
    val teacherLampDelay: Int?,
    @SerializedName("notification_flg")
    val notificationFlg: Int?,
    @SerializedName("teacher_textbook_rating")
    val teacherTextbookRating: Int?,
    @SerializedName("textbook_lesson_count")
    val textbookLessonCount: Int?,
    @SerializedName("textbook_reserve_count")
    val textbookReserveCount: Int?,
    @SerializedName("sapuri_coin")
    val sapuriCoin: Any?,
    @SerializedName("favorite_color")
    val favoriteColor: Any?,
    @SerializedName("avatar_short_message")
    val avatarShortMessage: Any?,
    @SerializedName("customer_support_flg")
    val customerSupportFlg: Int?,
    @SerializedName("birthday_show_flg")
    val birthdayShowFlg: Int?,
    @SerializedName("allow_show_details")
    val allowShowDetails: Int?,
    @SerializedName("avatar_image")
    val avatarImage: Any?,
    @SerializedName("background_color")
    val backgroundColor: Any?,
    @SerializedName("shadow_color")
    val shadowColor: Any?
)