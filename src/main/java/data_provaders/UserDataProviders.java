package data_provaders;

import dto.User;
import org.testng.annotations.DataProvider;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class UserDataProviders {


    @DataProvider
    public Iterator<User> userProvidersFromUsers_Wrong_Password() {
        List<User> list = new ArrayList<>();
//        Contact contact = positiveContact();
        try (BufferedReader bufferedReader
                     = new BufferedReader(new FileReader
                ("src/test/resources/data_csv/data_users_wrongPassword.csv"))) {
            String line = bufferedReader.readLine();
            while (line != null) {
                String[] splitArray = line.split(",");
                list.add(User.builder()
                        .username(splitArray[0])
                        .password(splitArray[1])
                        .build());
                line = bufferedReader.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("IO exception");
        }
        return list.listIterator();

    }

    @DataProvider
    public Iterator<User> userProvidersFromUsers_Wrong_Email() {
        List<User> list = new ArrayList<>();
//        Contact contact = positiveContact();
        try (BufferedReader bufferedReader
                     = new BufferedReader(new FileReader
                ("src/test/resources/data_csv/data_users_wrongEmail.csv"))) {
            String line = bufferedReader.readLine();
            while (line != null) {
                String[] splitArray = line.split(",");
                list.add(User.builder()
                        .username(splitArray[0])
                        .password(splitArray[1])
                        .build());
                line = bufferedReader.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("IO exception");
        }
        return list.listIterator();

    }


}
