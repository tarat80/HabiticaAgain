package com.example.habiticaagain.data.dataremote.notifications

import com.example.habiticaagain.data.dataremote.notifications.NotificationData
import com.example.habiticaagain.data.dataremote.notifications.NotificationGroup

open class GroupTaskNeedsWorkData : NotificationData {
    var group: NotificationGroup? = null

    var message: String? = null
}
