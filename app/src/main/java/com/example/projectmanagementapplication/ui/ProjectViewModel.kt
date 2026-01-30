package com.example.projectmanagementapplication.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectmanagementapplication.data.Project
import com.example.projectmanagementapplication.data.ProjectDatabase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ProjectViewModel(application: Application) : AndroidViewModel(application) {
    private val projectDao = ProjectDatabase.getDatabase(application).projectDao()

    private val _state = MutableStateFlow(ProjectState())
    val state: StateFlow<ProjectState> = _state.asStateFlow()

    init {
        handleIntent(ProjectIntent.LoadProjects)
    }

    fun handleIntent(intent: ProjectIntent) {
        when (intent) {
            is ProjectIntent.LoadProjects -> loadProjects()
            is ProjectIntent.AddProject -> addProject(intent.title, intent.description)
            is ProjectIntent.UpdateProject -> updateProject(intent.project)
            is ProjectIntent.DeleteProject -> deleteProject(intent.project)
            is ProjectIntent.ShowEditDialog -> {
                _state.value = _state.value.copy(selectedProject = intent.project, isEditing = true)
            }
            is ProjectIntent.DismissDialog -> {
                _state.value = _state.value.copy(selectedProject = null, isEditing = false)
            }
            is ProjectIntent.SelectProject -> {
                _state.value = _state.value.copy(selectedProject = intent.project)
            }
        }
    }

    private fun loadProjects() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            projectDao.getAllProjects().collectLatest { projects ->
                _state.value = _state.value.copy(projects = projects, isLoading = false)
            }
        }
    }

    private fun addProject(title: String, description: String) {
        viewModelScope.launch {
            projectDao.insertProject(Project(title = title, description = description))
            _state.value = _state.value.copy(selectedProject = null, isEditing = false)
        }
    }

    private fun updateProject(project: Project) {
        viewModelScope.launch {
            projectDao.updateProject(project)
            _state.value = _state.value.copy(selectedProject = null, isEditing = false)
        }
    }

    private fun deleteProject(project: Project) {
        viewModelScope.launch {
            projectDao.deleteProject(project)
        }
    }
}
