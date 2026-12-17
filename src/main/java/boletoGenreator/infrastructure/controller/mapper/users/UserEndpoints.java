package boletoGenreator.infrastructure.controller.mapper.users;

public class UserEndpoints {
    
    public static final String Search = "/users";
    public static final String UsersByPagination = "/users/?pagination={pagination}";
    public static final String UserData = "/{id}";

    public static final String LimitsData = "/limits/{id}";
}
