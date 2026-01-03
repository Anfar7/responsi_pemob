package com.tata.responsi

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.tata.responsi.databinding.FragmentHistoryBinding

class HistoryFragment : Fragment() {
    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!
    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseDatabase.getInstance("https://e-canteen-responsi-default-rtdb.asia-southeast1.firebasedatabase.app/").reference

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadHistoryFromRealtimeDatabase()
    }

    private fun loadHistoryFromRealtimeDatabase() {
        val uid = auth.currentUser?.uid
        if (uid == null) {
            binding.emptyHistoryLayout.visibility = View.VISIBLE
            return
        }

        binding.rvHistory.layoutManager = LinearLayoutManager(requireContext())

        db.child("orders").orderByChild("userId").equalTo(uid)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        val historyList = mutableListOf<DataSnapshot>()
                        snapshot.children.forEach { historyList.add(it) }

                        val sortedList = historyList.sortedByDescending { it.child("timestamp").value as Long }
                        
                        binding.rvHistory.adapter = HistoryAdapterRTDB(sortedList)
                        binding.rvHistory.visibility = View.VISIBLE
                        binding.emptyHistoryLayout.visibility = View.GONE
                    } else {
                        binding.rvHistory.visibility = View.GONE
                        binding.emptyHistoryLayout.visibility = View.VISIBLE
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    Log.e("HistoryFragment", "Database error: ${error.message}")
                }
            })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
