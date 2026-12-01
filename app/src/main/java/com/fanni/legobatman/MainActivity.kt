package com.fanni.legobatman

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val pickIsoRequest = 4101
    private var selectedIso: Uri? = null
    private lateinit var isoStatus: TextView
    private lateinit var playButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        selectedIso = savedInstanceState?.getString("iso_uri")?.let(Uri::parse)
        buildScreen()
        updateIsoStatus()
    }

    private fun buildScreen() {
        val scroll = ScrollView(this)
        scroll.setBackgroundColor(Color.rgb(10, 13, 22))

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 42, 28, 32)
        }

        val logo = TextView(this).apply {
            text = "LEGO\\nBATMAN"
            textSize = 38f
            setTextColor(Color.rgb(255, 207, 48))
            gravity = Gravity.CENTER
            setTypeface(null, android.graphics.Typeface.BOLD)
        }
        root.addView(logo, matchWrap())

        val subtitle = TextView(this).apply {
            text = "THE VIDEOGAME  •  PLAYSTATION 2"
            textSize = 12f
            letterSpacing = 0.12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 36)
        }
        root.addView(subtitle, matchWrap())

        val heading = TextView(this).apply {
            text = "GOTHAM CITY"
            textSize = 22f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setTypeface(null, android.graphics.Typeface.BOLD)
        }
        root.addView(heading, matchWrap())

        val description = TextView(this).apply {
            text = "Pilih image game PS2 milikmu untuk menyiapkan sesi bermain."
            textSize = 14f
            setTextColor(Color.rgb(190, 195, 207))
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 28)
        }
        root.addView(description, matchWrap())

        val selectButton = makeButton("PILIH FILE ISO")
        selectButton.setOnClickListener { openIsoPicker() }
        root.addView(selectButton, buttonParams())

        isoStatus = TextView(this).apply {
            textSize = 13f
            setTextColor(Color.rgb(210, 215, 225))
            gravity = Gravity.CENTER
            setPadding(8, 18, 8, 26)
        }
        root.addView(isoStatus, matchWrap())

        playButton = makeButton("PLAY")
        playButton.setOnClickListener { onPlayPressed() }
        root.addView(playButton, buttonParams())

        val note = TextView(this).apply {
            text = "PROTOTIPE LAUNCHER\\nMesin emulasi PS2 belum ditanamkan. Tombol PLAY belum menjalankan game."
            textSize = 12f
            setTextColor(Color.rgb(255, 190, 90))
            gravity = Gravity.CENTER
            setPadding(8, 30, 8, 0)
        }
        root.addView(note, matchWrap())

        scroll.addView(root)
        setContentView(scroll)
    }

    private fun openIsoPicker() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "*/*"
            putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("application/octet-stream", "*/*"))
        }
        startActivityForResult(intent, pickIsoRequest)
    }

    @Deprecated("Deprecated by Android API; kept for broad compatibility in this starter")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == pickIsoRequest && resultCode == RESULT_OK) {
            val uri = data?.data ?: return
            val flags = data.flags and
                (Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
            try {
                contentResolver.takePersistableUriPermission(uri, flags)
            } catch (_: SecurityException) {
                // Some document providers do not offer persistable permissions.
            }
            selectedIso = uri
            updateIsoStatus()
        }
    }

    private fun updateIsoStatus() {
        val uri = selectedIso
        isoStatus.text = if (uri == null) {
            "Belum ada ISO yang dipilih"
        } else {
            "ISO dipilih:\\n${uri.lastPathSegment ?: uri}"
        }
        playButton.isEnabled = uri != null
        playButton.alpha = if (uri != null) 1f else 0.45f
    }

    private fun onPlayPressed() {
        if (selectedIso == null) {
            Toast.makeText(this, "Pilih file ISO terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }
        Toast.makeText(
            this,
            "ISO tersimpan. Engine PS2 belum terintegrasi; game belum bisa dijalankan.",
            Toast.LENGTH_LONG
        ).show()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        selectedIso?.let { outState.putString("iso_uri", it.toString()) }
        super.onSaveInstanceState(outState)
    }

    private fun makeButton(label: String) = Button(this).apply {
        text = label
        textSize = 16f
        isAllCaps = false
        setTextColor(Color.BLACK)
        setBackgroundColor(Color.rgb(255, 204, 38))
        setPadding(12, 14, 12, 14)
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )

    private fun buttonParams() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    ).apply { bottomMargin = 8 }
}
