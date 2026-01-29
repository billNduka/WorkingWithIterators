import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class WorkingWithIterators
{

    static List<String> filterList(List<String> list, String key)
    {
        Iterator<String> iterator = list.iterator();

        while (iterator.hasNext()) {
            String word = iterator.next();

            if (word.contains(key)) {
                iterator.remove();
            }
        }
        return list;
    }

    public static void main(String[] args)
    {

        List<String> wordList = new ArrayList<>();

        wordList.add("Chore");
        wordList.add("Ending");
        wordList.add("Most");
        wordList.add("ready");
        wordList.add("Room");
        wordList.add("Heal");

        System.out.println(filterList(wordList, "o"));
    }
}
