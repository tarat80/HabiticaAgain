package com.example.habiticaagain.data.dataremote.notifications

import com.example.habiticaagain.data.dataremote.notifications.NotificationData

open class ItemReceivedData : NotificationData {
    var title: String? = null
    var text: String? = null
    var icon: String? = null
    var destination: String? = null
}
