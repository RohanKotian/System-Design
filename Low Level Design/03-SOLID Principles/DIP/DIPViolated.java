// Low level Module
class MySQLDatabase{
    public void saveToSQL(String data){
        System.out.println(
            "Executing SQL Query: INSERT INTO users VALUES('" 
            + data + "');"
        );
    }
}

// Low level Module
class MongoDBDatebase{
    public void saveToMongoDB(String data){
        System.out.println(
            "Executing MongoDB Function: db.users.insert({name: '" 
            + data + "');"
        );
    }
}

// High-level module (Tightly coupled)
class UserService{
    private final MySQLDatabase mySqlDb = new MySQLDatabase();
    private final MongoDBDatebase mongoDb = new MongoDBDatebase();

    public void storeUserToSQL(String user){
        // MySQL-specific code
        mySqlDb.saveToSQL(user);
    }
    
    public void storeUserToMongo(String user){
        // MongoDB-specific code
        mongoDb.saveToMongoDB(user);
    }
}

public class DIPViolated {
    public static void main(String[] args) {
        UserService service = new UserService();
        service.storeUserToSQL("Shaam");
        service.storeUserToMongo("Rohan");
    }
}
