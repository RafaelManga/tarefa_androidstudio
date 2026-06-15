package com.rafael.tarefa

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.d("HomeFragment", "onCreate chamado")
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onStart() {
        super.onStart()
        Log.d("HomeFragment", "onStart chamado")
    }

    override fun onResume() {
        super.onResume()
        Log.d("HomeFragment", "onResume chamado")
    }

    override fun onPause() {
        super.onPause()
        Log.d("HomeFragment", "onPause chamado")
    }

    override fun onStop() {
        super.onStop()
        Log.d("HomeFragment", "onStop chamado")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("HomeFragment", "onDestroy chamado")
    }
}