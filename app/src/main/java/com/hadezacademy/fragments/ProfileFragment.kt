package com.hadezacademy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.chip.Chip
import com.hadezacademy.R
import com.hadezacademy.utils.AuthManager

class ProfileFragment : Fragment() {

    private lateinit var authManager: AuthManager
    private lateinit var tvName: TextView
    private lateinit var tvUsername: TextView
    private lateinit var tvEmail: TextView
    private lateinit var chipRole: Chip
    private lateinit var chipMemberType: Chip
    private lateinit var layoutMemberType: android.view.View

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        authManager = AuthManager(requireContext())
        initViews(view)
        setupProfile()
    }

    private fun initViews(view: View) {
        tvName = view.findViewById(R.id.tv_profile_name)
        tvUsername = view.findViewById(R.id.tv_profile_username)
        tvEmail = view.findViewById(R.id.tv_profile_email)
        chipRole = view.findViewById(R.id.chip_role)
        chipMemberType = view.findViewById(R.id.chip_member_type)
        layoutMemberType = view.findViewById(R.id.layout_member_type)
    }

    private fun setupProfile() {
        val user = authManager.getCurrentUser()
        if (user != null) {
            tvName.text = user.fullName
            tvUsername.text = "@${user.username}"
            tvEmail.text = user.email

            // Set role chip
            chipRole.text = if (user.role == "admin") "Admin" else "Member"

            // Show member type only for members
            if (user.role == "member") {
                layoutMemberType.visibility = View.VISIBLE
                chipMemberType.text = if (user.memberType == "premium") "Premium" else "Regular"
            } else {
                layoutMemberType.visibility = View.GONE
            }
        }
    }
}
