package com.example.feature

class Box<T>(val data: T)

// This is OK --> api(projects.lib)
// val foo: LibBox<Unit> = LibBox(Unit)

// This is KO --> implementation(project(":lib")) (was api)
// val foo: Box<LibBox<Unit>> = Box(LibBox(Unit))
