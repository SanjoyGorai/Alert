package s.a

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.bumptech.glide.Glide
import com.google.gson.Gson
import java.util.Objects


class MainActivity : AppCompatActivity() {
    private lateinit var apiTxt: TextView
    lateinit var productImg: ImageView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        apiTxt = findViewById(R.id.api_txt)
        productImg = findViewById(R.id.product_img)

        // Volly
        val queue = Volley.newRequestQueue(this)
        val url = "https://fakestoreapi.com/products"
        val stringRequest = StringRequest(com.android.volley.Request.Method.GET, url,
            { response ->
//                val products = Products(
//                    1,
//                    "Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops",
//                    "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_.jpg",
//                )
//                apiTxt.text = products.title
//                Glide.with(this).load(products.img).into(productImg)
                val gson = Gson()
                val products = gson.fromJson(response, Array<Products>::class.java).toList()
                apiTxt.text = products.toString()

            },
            { error ->
                apiTxt.text = "That didn't work!"
            }
        )
        queue.add(stringRequest)

    }
}


class Products(id: Int, title: String, img: String) {
    val id: Int = id
    val title: String = title
    val img: String = img
}