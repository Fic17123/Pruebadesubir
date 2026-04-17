package ejemplo3_clases;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		person obj1=new person();
		obj1.name="Carolina Suarez";
		obj1.age=19;
		obj1.phone=961707688L;
		System.out.println(obj1.info());
		
		person obj2=new person("juan Chavez", 22, 996170768L);
		System.out.println(obj2.info());
		person []persons=new person[5];
		persons[0]=obj1;
		persons[1]=obj2;
		persons[2]=new person();
		persons[3]=new person("Felipe Bravo",19,928421242L);
		persons[4]=new person("Kathy Castro",21,964183680L);
		persons[2].name="Matias Guamani";
		persons[2].age=18;
		persons[2].phone=999819676L;
		System.out.println(persons[2].info());
		String nameFind="Kathy Castro";
		for(person p:persons) {
			if(p.name.equals(nameFind)) {
				System.out.println(p.info());
				nameFind=null;
				break;
			}		}
		if(nameFind!=null) {
			System.out.println("Registro no existente");
		}
		
	}

}