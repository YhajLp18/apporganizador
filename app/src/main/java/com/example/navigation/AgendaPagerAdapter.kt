package com.example.navigation

import android.graphics.Typeface
import android.view.Gravity
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class AgendaPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        // Fragment inline, sin archivo separado
        return object : Fragment() {
            override fun onCreateView(
                inflater: android.view.LayoutInflater,
                container: ViewGroup?,
                savedInstanceState: android.os.Bundle?
            ): android.view.View {
                val tv = TextView(requireContext())
                tv.layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                tv.gravity = Gravity.CENTER
                tv.textSize = 24f
                tv.setTypeface(tv.typeface, Typeface.BOLD)

                tv.text = when (position) {
                    0 -> "Pendientes"
                    1 -> "En progreso"
                    2 -> "Completadas"
                    else -> ""
                }
                return tv
            }
        }
    }
}
