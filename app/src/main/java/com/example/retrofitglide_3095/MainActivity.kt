package com.example.retrofitglide_3095

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitglide_3095.api.ApiConfig
import com.example.retrofitglide_3095.user.UserAdapter
import com.example.retrofitglide_3095.user.UserResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    private lateinit var adapter: UserAdapter
    private lateinit var rvUsers: RecyclerView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvUsers = findViewById(R.id.rvUsers)
        progressBar = findViewById(R.id.progressBar)

        // Inisialisasi adapter dengan callback klik
        adapter = UserAdapter(arrayListOf()) { user ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("EXTRA_NAME", "${user.first_name} ${user.last_name}")
            intent.putExtra("EXTRA_EMAIL", user.email)
            intent.putExtra("EXTRA_AVATAR_URL", user.avatar)
            startActivity(intent)
        }

        rvUsers.adapter = adapter
        rvUsers.layoutManager = LinearLayoutManager(this)

        getDataFromApi()
    }

    private fun getDataFromApi() {
        progressBar.visibility = View.VISIBLE
        val client = ApiConfig.getApiService().getListUsers()

        client.enqueue(object : Callback<UserResponse> {
            override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {
                progressBar.visibility = View.GONE
                if (response.isSuccessful) {
                    val responseBody = response.body()
                    if (responseBody != null) {
                        adapter.setData(responseBody.data)
                    }
                } else {
                    Log.e("Main", "onResponse: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                progressBar.visibility = View.GONE
                Log.e("Main", "onFailure: ${t.message}")
                Toast.makeText(this@MainActivity, "Gagal koneksi: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}