package met622.homework2;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class APICall {
    public static void main(String[] args){

        HttpClient client=HttpClient.newHttpClient();

        HttpRequest request=null;
        try{
            request=HttpRequest.newBuilder()
                    .uri(new URI("https://bored-api.appbrewery.com/filter?type=education"))
                    .GET()
                    .build();
        }
        catch (URISyntaxException e){
            System.out.println("There was a problem with your URL: "+e);
        }

        // IllegalArgumentException will catch URLs with unsupported schemes
        catch (IllegalArgumentException e) {
            System.out.println("The URL must start with https://: " + e);
        }

        // This will stop the call if either catch above ran, to prevent a crash
        if (request == null){
            System.out.println("No request was built.");
            return;
        }

        HttpResponse<String> response=null;
        try{

            response=client.send(request, HttpResponse.BodyHandlers.ofString());
            if(response.statusCode()>299){
                System.out.println("The URL is correct but there is no data, because: " + response.statusCode());
            }else {
                System.out.println("This is the data in that API:" + response.body());
                // Good block
                String file="data.json";
                try(FileWriter writer=new FileWriter(file)){
                    writer.write(response.body());
                    // Confirms the file was written
                    System.out.println("Response saved to " + file);
                }

                // Separated IOException to catch file writing problem, instead of it being assigned
                // as a server problem when it is not.
                catch (IOException e){
                    System.out.println("Could not write the response to " + file + ": " + e);
                }
            }
        } catch (InterruptedException | IOException e) {
            System.out.println("The server connection was interrupted"+e);
        }

        // Catch for anything not caught above.
        // Like in session 2 slides, it is the last catch.
        catch (Exception e){
            System.out.println("An unexpected error occurred: " + e);
        }

        // If the API call was successful, then read the saved file.
        if (response != null && response.statusCode() <= 299){
            ResponseFileReader fileReader = new ResponseFileReader();
            String savedText = fileReader.readFile("data.json");
            if (savedText != null){
                // search saved text for three words using regex
                String[] wordsToFind = {"learn", "hours", "language"};
                WordSearcher wordSearcher = new WordSearcher();
                Map<String, Integer> wordCounts = wordSearcher.searchWords(savedText, wordsToFind);

                // remember each search term and when it was searched
                SearchHistory searchHistory = new SearchHistory();
                for (String word : wordsToFind) {
                    searchHistory.addSearch(word);
                }

                // Print each word and its frequency in a k:v format
                System.out.println("Word Frequencies:");
                for (String word : wordCounts.keySet()) {
                    int count = wordCounts.get(word);
                    // singular == "time" otherwise == "times"
                    if (count == 1) {
                        System.out.println(word + ": " + count + " time");
                    } else {
                        System.out.println(word + ": " + count + " times");
                    }
                }

                // Search history
                searchHistory.printHistory();

            }
        }

    }
}