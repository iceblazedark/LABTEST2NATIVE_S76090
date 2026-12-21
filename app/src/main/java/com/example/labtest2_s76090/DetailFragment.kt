package com.example.labtest2_s76090

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.labtest2_s76090.databinding.FragmentDetailBinding

class DetailFragment : Fragment() {
    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CourseViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.d("LC_Detail", "onCreateView")
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d("LC_Detail", "onViewCreated")

        viewModel.selected.observe(viewLifecycleOwner) { course ->
            if (course == null) {
                binding.textDetail.text = getString(R.string.select_course)
            } else {
                binding.textDetail.text = "${course.code}\n${course.name}\n${getString(R.string.credit_hours, course.credits)}"
            }
        }

        binding.btnClear.setOnClickListener { viewModel.clear() }
    }

    override fun onDestroyView() {
        Log.d("LC_Detail", "onDestroyView")
        super.onDestroyView()
        _binding = null
    }
}
