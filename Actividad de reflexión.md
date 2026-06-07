1.¿Qué problema busca solucionar el patrón Factory Method?
Busca facilitar la creación de objetos sin tener que especificar directamente qué clase se va a usar. Esto hace que el código sea más organizado y fácil de modificar.

2.¿Por qué no es recomendable crear objetos directamente en todas las clases del sistema?
Porque si en algún momento cambia la forma de crear un objeto, habría que modificar muchas clases. Esto hace el sistema más difícil de mantener.

3.¿Qué función cumple la fábrica dentro del patrón?
La fábrica se encarga de crear los objetos según la necesidad. Así, las demás clases no tienen que preocuparse por cómo se crean.

4.¿Cuál es la diferencia entre el producto y los productos concretos?
El producto es la interfaz o clase general que define lo que debe hacer un objeto. Los productos concretos son las implementaciones específicas que realizan esas funciones de diferentes maneras.

5.¿Qué ventajas aporta Factory Method en aplicaciones desarrolladas con Spring Boot?
Ayuda a tener un código más ordenado, facilita agregar nuevas funcionalidades y hace que la aplicación sea más fácil de mantener y escalar.

6.¿Qué ocurriría si fuera necesario agregar un nuevo tipo de objeto al sistema?
Solo sería necesario crear una nueva clase para ese objeto y actualizar la fábrica para que pueda generarlo. El resto del sistema seguiría funcionando sin cambios importantes.

7.¿Cómo se relaciona Factory Method con el principio de bajo acoplamiento?
Porque las clases no dependen directamente de las implementaciones concretas, sino de una interfaz o tipo general. Esto reduce la dependencia entre componentes y facilita realizar cambios en el futuro.
