//package com.example.smartexpensetracker
//
//import android.app.Application
//import com.example.smartexpensetracker.data.local.ExpenseDatabase
//
//class ExpenseApp : Application() {
//    val database by lazy { ExpenseDatabase.getDatabase(this) }
//
//    override fun onCreate() {
//        super.onCreate()
//        instance = this
//    }
//
//    companion object {
//        lateinit var instance: ExpenseApp
//            private set
//    }
//}

package com.example.smartexpensetracker

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class ExpenseApp : Application()

