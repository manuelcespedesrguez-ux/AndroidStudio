package com.example.b23fragmentmanager

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListAdapter
import android.widget.ListView
import androidx.fragment.app.ListFragment


class MasterFragment : ListFragment() {

    private var mOnMasterSelectedListener: OnMasterSelectedListener? = null

    interface OnMasterSelectedListener {
        fun onItemSelected(position: Int)
    }

    fun setOnMasterSelectedListener(listener: OnMasterSelectedListener) {
        mOnMasterSelectedListener = listener
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val obras = Shakespeare.TITLES

        val obrasAdapter: ListAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            obras
        )
        listAdapter = obrasAdapter
        listView.choiceMode = ListView.CHOICE_MODE_SINGLE

        listView.setOnItemClickListener { _, _, position, _ ->
            mOnMasterSelectedListener?.onItemSelected(position)
        }
    }
}