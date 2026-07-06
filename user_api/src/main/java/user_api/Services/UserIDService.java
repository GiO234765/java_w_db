package user_api.Services;

public class UserIDService {
    public boolean IDService(int chId){
        return chId>=1000 && chId<=9999;
    }
}
