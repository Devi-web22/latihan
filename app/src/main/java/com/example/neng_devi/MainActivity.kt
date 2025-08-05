package com.example.neng_devi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
private lateinit var user :EditText
private lateinit var password:EditText
private lateinit var login:Button
private lateinit var usr:String
private lateinit var pwd:String


class MainActivity : AppCompatActivity() {

    private lateinit var dbhelper:userdatabasehepler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        dbhelper = userdatabasehepler(this)

        user=findViewById(R.id.username)
        password=findViewById(R.id.password)
        login=findViewById(R.id.button)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets


        }

        login.setOnClickListener() {
            usr = user.text.toString()
            pwd = password.text.toString()


            if (usr.isEmpty() || pwd.isEmpty()) {
                Toast.makeText(this,"Harap isi semua field", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val isValid =dbhelper.checkuser(usr, pwd)
            if (isValid) {
                Toast.makeText(this,"Login Berhasil", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this@MainActivity, Home::class.java))

                intent.putExtra("username", usr)
                startActivity(intent)

                finish()
            }


             else {
                AlertDialog.Builder(this).apply {
                    setCancelable(false)
                    setMessage("Username atau Password Salah !")
                    setPositiveButton("Keluar") { _, _ ->
                        finishAndRemoveTask()
                        Toast.makeText(applicationContext, "Ulah Kapok", Toast.LENGTH_SHORT).show()
                    }
                    setNegativeButton("Ulangi") { dialog, _ ->
                        dialog.cancel()
                    }
                    create()
                    show()
                }
            }
        }
        }

}