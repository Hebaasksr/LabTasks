package sa.edu.iau.cshj.lab05.navigation

import kotlinx.serialization.Serializable

@Serializable                              // needs nothing to open
object Home

@Serializable                              // needs nothing to open
object CourseList

@Serializable                              // needs a course code
data class CourseDetail(val code: String)
