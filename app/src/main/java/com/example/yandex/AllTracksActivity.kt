
package com.example.yandex

import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.yandex.domain.model.Track

class AllTracksActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_all_tracks)

        findViewById<ImageButton>(R.id.backButton).setOnClickListener {
            finish()
        }

        val tracks = listOf(
            Track("Владивосток 2000", "Мумий Троль", "2:38"),
            Track("Группа крови", "Кино", "4:43"),
            Track("Не смотри назад", "Ария", "5:12"),
            Track("Звезда по имени Солнце", "Кино", "3:45"),
            Track("Лондон", "Аквариум", "4:32"),
            Track("На заре", "Альянс", "3:50"),
            Track("Перемен", "Кино", "4:56"),
            Track("Розовый фламинго", "Сплин", "3:15"),
            Track("Танцевать", "Мельница", "3:42"),
            Track("Чёрный бумер", "Серега", "4:01")
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = TracksAdapter(tracks)
    }
}