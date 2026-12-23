package com.vishu.threesixnine

object LatestMessage {
    @Volatile var title: String = ""
    @Volatile var text: String = ""
    @Volatile var packageName: String = ""
}
