package com.example.toilettracker.views.toiletlist

import com.example.toilettracker.ToiletModel

interface OnToiletListener {
    fun onToiletClick(toilet: ToiletModel)
    fun onToiletLongClick(toilet: ToiletModel): Boolean
}