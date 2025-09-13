package com.example.safenow.ui.home

data class EmergencyInfo(
    val name: String,
    val dob: String,
    val bloodGroup: String,
    val emergencyContact1: String,
    val emergencyContact2: String
) {
    override fun toString(): String {
        return "EmergencyInfo(name='$name', dob='$dob', bloodGroup='$bloodGroup', emergencyContact1='$emergencyContact1', emergencyContact2='$emergencyContact2')"
    }
}