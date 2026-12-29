package com.calendar2027

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import java.util.Calendar

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(20, 30, 20, 20)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "CALENDAR 2027"
        title.textSize = 26f
        title.setTextColor(Color.BLACK)
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val month = Spinner(this)
        val months = arrayOf(
            "January", "February", "March", "April",
            "May", "June", "July", "August",
            "September", "October", "November", "December"
        )
        month.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            months
        )
        layout.addView(month)

        val calendarView = CalendarView(this)
        val cal = Calendar.getInstance()
        cal.set(2027, 0, 1)
        calendarView.date = cal.timeInMillis
        calendarView.minDate = cal.timeInMillis
        cal.set(2027, 11, 31)
        calendarView.maxDate = cal.timeInMillis
        layout.addView(calendarView)

        month.onItemSelectedListener =
            object : android.widget.AdapterView.OnItemSelectedListener {
                override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
                override fun onItemSelected(
                    parent: android.widget.AdapterView<*>?,
                    view: android.view.View?,
                    position: Int,
                    id: Long
                ) {
                    val c = Calendar.getInstance()
                    c.set(2027, position, 1)
                    calendarView.date = c.timeInMillis
                }
            }

        setContentView(layout)
    }
}
