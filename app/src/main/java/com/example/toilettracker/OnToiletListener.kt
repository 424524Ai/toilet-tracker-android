package com.example.toilettracker

interface OnToiletListener {
    fun onToiletClick(toilet: ToiletModel)
    fun onToiletLongClick(toilet: ToiletModel): Boolean
}