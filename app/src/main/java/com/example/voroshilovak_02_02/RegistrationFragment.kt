package com.example.voroshilovak_02_02

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.DialogTitle
import com.google.android.material.snackbar.Snackbar

class RegistrationFragment : Fragment() {

    lateinit var login:EditText
    lateinit var password:EditText
    lateinit var pref:SharedPreferences
    lateinit var button:AppCompatButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_registration, container, false)

        login = view.findViewById(R.id.login)
        password = view.findViewById(R.id.password)
        button = view.findViewById(R.id.start)

        pref = requireActivity().getPreferences(Context.MODE_PRIVATE)

        login.setText(pref.getString("login", ""))
        password.setText(pref.getString("password", ""))

        button.setOnClickListener{
            if (login.text.isNullOrEmpty() || password.text.isNullOrEmpty()){

                AlertDialog.Builder(requireContext(), id)
                    .setTitle("Введите логин и пароль")
                    .setPositiveButton("ОК", null)
                    .show()
            }
            else{
                val ed = pref.edit()
                ed.putString("login", login.text.toString())
                ed.putString("password", password.text.toString())
                ed.apply()

                val fragment = CalculateFragment()
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit()
            }
        }


        return view
    }
}