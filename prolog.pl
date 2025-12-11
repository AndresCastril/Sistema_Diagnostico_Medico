
% HECHOS DINÁMICOS

% Se cargan desde MySQL en tiempo de ejecución

:- dynamic enfermedad/3.    % enfermedad(Nombre, ListaSintomas, Recomendacion)
:- dynamic categoria/2.     % categoria(Enfermedad, Categoria)


% REGLAS ESTÁTICAS


% todos_en_lista/2 (auxiliar recursiva)

% Verifica que todos los elementos de la primera lista
% estén contenidos en la segunda lista.

todos_en_lista([], _).
todos_en_lista([H|T], Lista) :-
    member(H, Lista),
    todos_en_lista(T, Lista).

% coincide_sintomas/3
% Verdadero si TODOS los síntomas de la enfermedad están
% en los síntomas reportados por el usuario.

coincide_sintomas(SintomasUsuario, Nombre, Recomendacion) :-
    enfermedad(Nombre, ListaSintomas, Recomendacion),
    todos_en_lista(ListaSintomas, SintomasUsuario).


% diagnostico/3
% Devuelve una enfermedad que coincide con AL MENOS UN
% síntoma ingresado por el usuario.

diagnostico(SintomasUsuario, Nombre, Recomendacion) :-
    enfermedad(Nombre, ListaSintomas, Recomendacion),
    member(Sintoma, SintomasUsuario),
    member(Sintoma, ListaSintomas).


% diagnostico_categoria/4
% Devuelve enfermedades de una categoría específica.

diagnostico_categoria(Categoria, Nombre, ListaSintomas, Recomendacion) :-
    categoria(Nombre, Categoria),
    enfermedad(Nombre, ListaSintomas, Recomendacion).

% recomendacion/2
% Devuelve la recomendación de una enfermedad específica.

recomendacion(Nombre, Recomendacion) :-
    enfermedad(Nombre, _, Recomendacion).


% enfermedades_cronicas/1
% Devuelve enfermedades de categoría crónica.

enfermedades_cronicas(Nombre) :-
    categoria(Nombre, cronica).

% enfermedades_por_sintoma/2
% Devuelve enfermedades que contienen un síntoma específico.

enfermedades_por_sintoma(Sintoma, Nombre) :-
    enfermedad(Nombre, ListaSintomas, _),
    member(Sintoma, ListaSintomas).