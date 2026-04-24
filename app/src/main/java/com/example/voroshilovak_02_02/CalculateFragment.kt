package com.example.voroshilovak_02_02

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.widget.AppCompatButton

class CalculateFragment : Fragment() {

    lateinit var button: AppCompatButton
    lateinit var inputSpinner: Spinner
    lateinit var outputSpinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_calculate, container, false)

        button = view.findViewById(R.id.calculate)

        button.setOnClickListener{
            val fragment = ResultFragment()
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit()
        }

        inputSpinner = view.findViewById(R.id.input_spinner)
        outputSpinner = view.findViewById(R.id.output_spinner)

        var items = listOf<String>("Байт", "Килобайт", "Мегабайт", "Гигабайт")

        val adapter = ArrayAdapter<String>(requireContext(), android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        inputSpinner.adapter = adapter
        outputSpinner.adapter = adapter

        return view
    }
}