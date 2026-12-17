package sa.edu.iau.cshj.studyplanner.navigation

import kotlinx.serialization.Serializable

@Serializable                              // needs nothing to open
object PlannerHome

@Serializable                              // needs the title of the tapped task
data class TaskDetail(val title: String)
