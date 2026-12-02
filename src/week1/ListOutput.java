package week1;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ListOutput {
	
	public static void main(String[] args) {
		List<Integer> values = Arrays.asList(1, 2, 3,4, 5, 6,7,8);
		System.out.println(values);
		
		for (int i = 0; i < values.size(); i++) {
			System.out.print(values.get(i) + ", ");
		}
		System.out.println();
		
		for (Integer value: values) {
			System.out.print(value + ", ");
		}
		System.out.println();
		
		values.forEach(new Consumer<Integer>() {

			@Override
			public void accept(Integer value) {
				// TODO Auto-generated method stub
				System.out.print(value + ", ");
			}
			
		});
		System.out.println();
				
		values.forEach((Integer value)->System.out.print(value + ", "));
		System.out.println();

		values.forEach((value)->System.out.print(value + ", "));
		System.out.println();
		
		
		values.forEach(value->System.out.print(value + ", "));
		System.out.println();
		
		values.forEach(System.out::print);
		System.out.println();
		
		
		System.out.println(values.stream()
									.parallel()
									.filter(e -> e % 2 == 0)
									.mapToInt(e -> e*2)
									.sum()
									);		
	}

}
