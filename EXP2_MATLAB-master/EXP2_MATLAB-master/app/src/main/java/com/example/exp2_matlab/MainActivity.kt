package com.example.exp2_matlab
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val panEditText = findViewById<EditText>(R.id.editTextPan)
        val pincodeEditText = findViewById<EditText>(R.id.editTextPincode)
        val validateButton = findViewById<Button>(R.id.buttonValidate)

        validateButton.setOnClickListener {

            val pan = panEditText.text.toString().trim()
            val pincode = pincodeEditText.text.toString().trim()

            if (pan.isEmpty() || pincode.isEmpty()) {
                Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val panPattern = Regex("^[A-Z0-9]{10}$")
            if (!pan.matches(panPattern)) {
                Toast.makeText(this, "Invalid PAN Number (Must be 10 Alphanumeric Characters)", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            val pincodePattern = Regex("^[0-9]{6}$")
            if (!pincode.matches(pincodePattern)) {
                Toast.makeText(this, "Invalid Pincode (Must be 6 Digits)", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Validation Successful ✅", Toast.LENGTH_LONG).show()
        }
    }
}