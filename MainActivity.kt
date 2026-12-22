package com.ista.profilphoto

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var imgProfile: ImageView
    private lateinit var tvStatus: TextView

    // 1. Ouvrir la caméra et recevoir la photo
    private val takePhoto =
        registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
            if (bitmap != null) {
                imgProfile.setImageBitmap(bitmap)
                tvStatus.text = "Photo enregistrée ✅"
            }
        }

    // 2. Demander la permission CAMERA
    private val askCamera =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                takePhoto.launch(null)
            } else {
                tvStatus.text = "Caméra refusée ❌"
                Toast.makeText(
                    this,
                    "Sans caméra, pas de photo de profil",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imgProfile = findViewById(R.id.imgProfile)
        tvStatus = findViewById(R.id.tvStatus)

        findViewById<Button>(R.id.btnPhoto).setOnClickListener { onPhotoClick() }

        // Bonus : supprimer la photo
        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            imgProfile.setImageDrawable(null)
            tvStatus.text = "Aucune photo"
        }
    }

    // 3. Vérifier, puis ouvrir la caméra ou demander la permission
    private fun onPhotoClick() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            == PackageManager.PERMISSION_GRANTED
        ) {
            takePhoto.launch(null)
        } else {
            askCamera.launch(Manifest.permission.CAMERA)
        }
    }
}