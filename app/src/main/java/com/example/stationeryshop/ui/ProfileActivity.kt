package com.example.stationeryshop.ui

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.util.Base64
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.stationeryshop.R
import com.example.stationeryshop.utils.PrefManager
import java.io.ByteArrayOutputStream
import java.util.*

class ProfileActivity : AppCompatActivity() {

    private lateinit var imgProfile: ImageView
    private lateinit var tvFirstName: TextView
    private lateinit var tvLastName: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvBirthDate: TextView
    private lateinit var pref: PrefManager

    private val REQUEST_CAMERA = 1
    private val REQUEST_GALLERY = 2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        pref = PrefManager(this)

        imgProfile = findViewById(R.id.imgProfile)
        tvFirstName = findViewById(R.id.tvFirstName)
        tvLastName = findViewById(R.id.tvLastName)
        tvEmail = findViewById(R.id.tvEmail)
        tvBirthDate = findViewById(R.id.tvBirthDate)

        loadData()

        tvFirstName.setOnClickListener { editField("firstName", tvFirstName, "Ім'я") }
        tvLastName.setOnClickListener { editField("lastName", tvLastName, "Прізвище") }
        tvEmail.setOnClickListener { editField("email", tvEmail, "Email") }

        tvBirthDate.setOnClickListener { showDatePicker() }

        findViewById<Button>(R.id.btnChangePhoto).setOnClickListener {
            showPhotoDialog()
        }
    }

    private fun loadData() {
        tvFirstName.text = pref.getFirstName()
        tvLastName.text = pref.getLastName()
        tvEmail.text = pref.getEmail()
        tvBirthDate.text = pref.getBirthDate()

        val imageString = pref.getPhoto()
        if (imageString != null) {
            val bytes = Base64.decode(imageString, Base64.DEFAULT)
            val bitmap = android.graphics.BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
            imgProfile.setImageBitmap(bitmap)
        }
    }

    private fun editField(key: String, textView: TextView, title: String) {
        val input = EditText(this)
        input.setText(textView.text)

        AlertDialog.Builder(this)
            .setTitle("Редагувати $title")
            .setView(input)
            .setPositiveButton("Зберегти") { _, _ ->
                val value = input.text.toString()
                textView.text = value

                when (key) {
                    "firstName" -> pref.saveFirstName(value)
                    "lastName" -> pref.saveLastName(value)
                    "email" -> pref.saveEmail(value)
                }
            }
            .setNegativeButton("Скасувати", null)
            .show()
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()

        DatePickerDialog(
            this,
            { _, year, month, day ->
                val date = String.format("%02d.%02d.%d", day, month + 1, year)
                tvBirthDate.text = date
                pref.saveBirthDate(date)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun showPhotoDialog() {
        val options = arrayOf("Камера", "Галерея")

        AlertDialog.Builder(this)
            .setTitle("Обрати фото")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> openCamera()
                    1 -> openGallery()
                }
            }
            .show()
    }

    private fun openCamera() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        startActivityForResult(intent, REQUEST_CAMERA)
    }

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        startActivityForResult(intent, REQUEST_GALLERY)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == Activity.RESULT_OK) {
            when (requestCode) {
                REQUEST_CAMERA -> {
                    val bitmap = data?.extras?.get("data") as Bitmap
                    imgProfile.setImageBitmap(bitmap)
                    saveImage(bitmap)
                }

                REQUEST_GALLERY -> {
                    val uri = data?.data
                    val bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri)
                    imgProfile.setImageBitmap(bitmap)
                    saveImage(bitmap)
                }
            }
        }
    }

    private fun saveImage(bitmap: Bitmap) {
        val stream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
        val byteArray = stream.toByteArray()
        val encoded = Base64.encodeToString(byteArray, Base64.DEFAULT)

        pref.savePhoto(encoded)
    }
}