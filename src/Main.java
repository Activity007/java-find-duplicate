import java.util.Arrays;
import java.util.Objects;

public class Main {
    /*static Number findMaximum(Number[]numbers){
        Number max=numbers[0];
        for (Number number:numbers){
            if (Double.parseDouble(String.valueOf(max))<Double.parseDouble(String.valueOf(number))){
                max = number;
            }
        }
        return max;
    }*/
    static Object [] findDuplicate(Object[]data){
        Object[] duplicateElements = new Object[data.length];
        int index = 0;
        for (int i=0; i< data.length;i++){
            boolean exists = false;
            for (int j=0;j<index;j++){
                if (duplicateElements[j].equals(data[i])){
                    exists=true;
                    break;
                }
            }
            if (!exists){
                duplicateElements[index++] = data[i];
            }
        }
        for (int i=index;i< duplicateElements.length;i++){
            duplicateElements[i] = "_";
        }
        return duplicateElements;
    }
    public static void main(String[] args) {
       String [] names ={"coco","coco","jully","Liza","jam","jully"};
        System.out.println(Arrays.toString(findDuplicate(names)));

    }
}