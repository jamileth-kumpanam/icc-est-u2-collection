package structures.maps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import models.Person;

public class Maps {
    
    public Map<String, Integer> construirHashMap(){

        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("A", 2);
        hashMap.put("B", 3);
        hashMap.put("A", 5);

        hashMap.size();
        for(int i = 0; i < hashMap.size(); i++){
            System.out.println(hashMap.values().toArray()[i]);
        }
        for(String key : hashMap.keySet()){
            System.out.println("Llave: " + key + "Valor: " + hashMap.get(key));
        }
        return hashMap;
    }

    public Map<String, Integer> construirLinkedHashMap(){
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("A", 2);
        linkedHashMap.put("B", 3);
        linkedHashMap.put("A", 5);
        linkedHashMap.put("C", 50);
        linkedHashMap.put("D", 5);
        linkedHashMap.put("F", 3);
        linkedHashMap.put("G", 8);
        linkedHashMap.put("H", 85);
        linkedHashMap.put("I", 5);
        System.out.println(linkedHashMap.values());
        System.out.println(linkedHashMap.keySet());
        return linkedHashMap;
    }

    public Map<String, Integer> contruirTreeMap(){
        Map<String, Integer> treemap = new TreeMap<>();
        treemap.put("B", 3);
        treemap.put("C", 50);
        treemap.put("A", 2);
        treemap.put("I", 5);
        treemap.put("F", 3);
        treemap.put("D", 5);
        treemap.put("G", 8);
        treemap.put("H", 85);
        treemap.put("A", 5);

        return treemap;
    }

    public Map<Person, Integer> contruirTreeMapPersons(){
        Map<Person, Integer> treePersons = new TreeMap<>();
        treePersons.put(new Person("Carlos", 23), 1000);
        treePersons.put(new Person("Ana", 30), 2000);
        treePersons.put(new Person("Luis", 18), 3000);
        treePersons.put(new Person("Ana", 20), 4000);
        treePersons.put(new Person("Andres", 23), 5000);
        treePersons.put(new Person("Luis", 18), 6000);

        return treePersons;
    }

    public void printFilter(Map<Person, Integer> treePersons){
        /*
        Imprimir todas las personas que el valor sea > 2000
        y la edad sea >= 20
         */

        for(Person person : treePersons.keySet()){
            Integer value = treePersons.get(person);
            if(value > 2000 && person.getAge() >= 20){
                System.out.println("Persona: " + person + " Valor: " + value);
            }   
        }    
    }

    public Map<Integer, Person> contruirTreeMapsersons(){
        Map<Integer, Person> personas = new TreeMap<>();
        personas.put(11, new Person("Carlos", 23));
        personas.put(9, new Person("Ana", 23));
        personas.put(70, new Person("Luis", 18));
        personas.put(8, new Person("Ana", 20));
        personas.put(7, new Person("Andres", 23));
        personas.put(10, new Person("Luis", 18));

        return personas;
    }

    public Map<Integer, Person> construirTreeMapPersonObj(){
        List<Person> list = new ArrayList<>();
        list.add(new Person("Carlos", 23, 123));
        list.add(new Person("Ana", 30, 124));
        list.add(new Person("Luis", 18, 125));
        list.add(new Person("Ana", 20, 126));
        list.add(new Person("Andres", 23, 127));
        list.add(new Person("Luis", 18, 128));

        /*
        Ordene por la edad y nombre y que no
        permita duplicados por la cedula
        Map<Cedula, Persona
         */

         Map<Integer, Person> persons = new TreeMap<>();
         /*
         For al listado para ingresar todas al mapa
         persons.put(cedula_Persona, Persona);
          */
        for (Person p : list){
            persons.put(p.getCedula(), p);
        }
        return persons;
    }
}
