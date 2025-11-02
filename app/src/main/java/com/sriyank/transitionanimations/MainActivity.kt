package com.sriyank.transitionanimations

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.transition.*
import android.view.View
import android.widget.FrameLayout

class MainActivity : AppCompatActivity() {

	private lateinit var scene1: Scene
	private lateinit var scene2: Scene
	private lateinit var currentScene: Scene
	private lateinit var transition: Transition
	private lateinit var transitionSet: TransitionSet

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		setContentView(R.layout.activity_main)

		val sceneRootFrameLayout = findViewById<FrameLayout>(R.id.sceneRootFrameLayout)

		// Step 1: Create a Scene object for both the starting and ending layout
		scene1 = Scene.getSceneForLayout(sceneRootFrameLayout, R.layout.scene1, this)
		scene2 = Scene.getSceneForLayout(sceneRootFrameLayout, R.layout.scene2, this)

		scene1.enter()
		currentScene = scene1

		// Step 2: Create a Transition object to define what type of animation you want
		transition = TransitionInflater.from(this).inflateTransition(R.transition.example_1)
//		transition = TransitionInflater.from(this).inflateTransition(R.transition.example_2)
//		transition = TransitionInflater.from(this).inflateTransition(R.transition.example_3)
//		transition = TransitionInflater.from(this).inflateTransition(R.transition.example_4)
	}

	fun onClick(view: View) {	// will be executed on click of root layout of activity_main.xml
		// Step 3: Call TransitionManager.go() to run animation

		currentScene = if (currentScene === scene1) {
			TransitionManager.go(scene2, transition)
			scene2
		} else {
			TransitionManager.go(scene1, transition)
			scene1
		}
	}
}
