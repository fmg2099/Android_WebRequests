package com.example.ejemplonavigation

import android.graphics.BitmapFactory
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import okhttp3.*
import org.json.JSONObject
import java.io.IOException

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [DatoPerturbador.newInstance] factory method to
 * create an instance of this fragment.
 */
class DatoPerturbador : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_dato_perturbador, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val labeldato : TextView = view.findViewById<TextView>(R.id.labelDato)
        val imageHolder: ImageView = view.findViewById<ImageView>(R.id.imageHolder)
        val imageProgressBar: ProgressBar = view.findViewById<ProgressBar>(R.id.imageProgressBar)
        val imageUrl : String = "https://cataas.com/cat?width=800&height=800"

        //activar la barra de progreso antes de hacer el request
        //existen tres valores para la barra de progreso: VISIBLE, INVISIBLE y GONE
        // INVISIBLE oculta la barra de progreso pero sigue ocupando espacio en la pantalla,
        // mientras que GONE oculta la barra de progreso y ya no ocupa espacio en la pantalla
        activity?.runOnUiThread {
            imageProgressBar.visibility = View.VISIBLE
        }

        val client = OkHttpClient()
        val request = Request.Builder()
            .url("http://monsterballgo.com/api/datoperturbador")
            .build()
        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException)
            {
                labeldato.text = "Request Failed"
            }

            override fun onResponse(call: Call, response: Response)
            {
                response.body.string()?.let { responseBody ->
                    val json = JSONObject(responseBody)
                    activity?.runOnUiThread {
                        labeldato.text = json.optString("text", "texto vacio")
                    }
                }
            }
        })

        val imageRequest = Request.Builder().url(imageUrl).build()
        client.newCall(imageRequest).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                Log.e("DatoPerturbador", "Error al descargar la imagen", e)
            }
            override fun onResponse(call: Call, response: Response) {
                response.body.byteStream().let{ inputStream ->
                    val bitmap = BitmapFactory.decodeStream(inputStream)
                    activity?.runOnUiThread {
                        imageProgressBar.visibility = View.GONE
                        imageHolder.setImageBitmap(bitmap)
                    }
                }
            }
        })
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment DatoPerturbador.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            DatoPerturbador().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}