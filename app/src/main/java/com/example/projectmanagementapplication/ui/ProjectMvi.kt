package com.example.projectmanagementapplication.ui

import com.example.projectmanagementapplication.data.Project

data class ProjectState(
    val projects: List<Project> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedProject: Project? = null,
    val isEditing: Boolean = false
)

sealed class ProjectIntent {
    object LoadProjects : ProjectIntent()
    data class AddProject(val title: String, val description: String) : ProjectIntent()
    data class UpdateProject(val project: Project) : ProjectIntent()
    data class DeleteProject(val project: Project) : ProjectIntent()
    data class SelectProject(val project: Project?) : ProjectIntent()
    data class ShowEditDialog(val project: Project?) : ProjectIntent()
    object DismissDialog : ProjectIntent()
}
