
% HECHOS DINÁMICOS


:- dynamic enfermedad/3.
:- dynamic categoria/2.
:- dynamic historial/3.


% FUNCIONES AUXILIARES 

% pertenece/2 - Verifica si un elemento está en una lista
pertenece(X, [X|_]).
pertenece(X, [_|T]) :- pertenece(X, T).

% todos_en_lista/2 - Verifica que todos los elementos de Lista1 estén en Lista2
todos_en_lista([], _).
todos_en_lista([H|T], Lista) :-
    pertenece(H, Lista),
    todos_en_lista(T, Lista).

% alguno_en_lista/2 - Verifica que al menos un elemento de Lista1 esté en Lista2
alguno_en_lista([H|_], Lista) :- pertenece(H, Lista).
alguno_en_lista([_|T], Lista) :- alguno_en_lista(T, Lista).

% REGLAS DEL SISTEMA EXPERTO



% coincide_sintomas/3 - TODOS los síntomas de la enfermedad están en los del usuario
coincide_sintomas(SintomasUsuario, Nombre, Recomendacion) :-
    enfermedad(Nombre, ListaSintomas, Recomendacion),
    todos_en_lista(ListaSintomas, SintomasUsuario).

% diagnostico/3 - AL MENOS UN síntoma coincide
diagnostico(SintomasUsuario, Nombre, Recomendacion) :-
    enfermedad(Nombre, ListaSintomas, Recomendacion),
    alguno_en_lista(SintomasUsuario, ListaSintomas).

% diagnostico_categoria/4 - Enfermedades de una categoría específica
diagnostico_categoria(Categoria, Nombre, ListaSintomas, Recomendacion) :-
    categoria(Nombre, Categoria),
    enfermedad(Nombre, ListaSintomas, Recomendacion).

% recomendacion/2 - Obtener recomendación de una enfermedad
recomendacion(Nombre, Recomendacion) :-
    enfermedad(Nombre, _, Recomendacion).

% enfermedades_cronicas/1 - Enfermedades crónicas
enfermedades_cronicas(Nombre) :-
    categoria(Nombre, cronica).

% enfermedades_por_sintoma/2 - Enfermedades que tienen un síntoma
enfermedades_por_sintoma(Sintoma, Nombre) :-
    enfermedad(Nombre, ListaSintomas, _),
    pertenece(Sintoma, ListaSintomas).

% obtener_historial/3 - Obtiene historial de un usuario
obtener_historial(Documento, Enfermedad, Sintomas) :-
    historial(Documento, Enfermedad, Sintomas).