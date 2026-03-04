package org.delcom.pam_p4_ifs18005.helper

class ConstHelper {

    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),

        // Plants
        Plants(path = "plants"),
        PlantsAdd(path = "plants/add"),
        PlantsDetail(path = "plants/{plantId}"),
        PlantsEdit(path = "plants/{plantId}/edit"),

        // Swords
        Swords("swords"),
        SwordsAdd("swords/add"),
        SwordsDetail("swords/{swordId}"),
        SwordsEdit("swords/{swordId}/edit"),
    }
}