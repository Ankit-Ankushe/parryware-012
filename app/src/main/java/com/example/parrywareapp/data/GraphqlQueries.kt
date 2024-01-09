package com.example.parrywareapp.data

object GraphqlQueries {
    val fetchToolsQuery: String by lazy {
        "query{\n  getTools{\n    tools{\n      id\n      name\n      description\n      code\n    }\n    error{\n      message\n    }\n  }\n}"
    }
}

// Tools Fetch Request
class ToolsFetchRequest(val variables: String){
    val query : String = GraphqlQueries.fetchToolsQuery
}

class productCategoriesFetchRequest(){

}