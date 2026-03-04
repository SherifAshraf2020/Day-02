package com.example.stateflowandstateshared

import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


fun main(){
    runBlocking {
        val sharedFlow= MutableSharedFlow<Int>(1,0, onBufferOverflow = BufferOverflow.DROP_LATEST)
      launch {
          sharedFlow.collect {
              println("first collecting $it")
              delay(2000)
              println("first collector $it")
          }
        }
        launch {
            sharedFlow.collect {
                println("second collecting $it")
                delay(2000)
                println("second collector $it")
            }
        }
        sharedFlow.emit(1)
        sharedFlow.emit(2)
        delay(1000)
        sharedFlow.emit(3)
        delay(1000)
        sharedFlow.emit(4)
        delay(1000)
        sharedFlow.emit(5)


//
//        val stateFlow= MutableStateFlow(0)
//
//        launch {
//            stateFlow.collect {
//                println(" collecting $it")
//            }
//
//        }
//        stateFlow.update{
//            it+1
//        }
//        stateFlow.update{
//            it+1
//        }
//        delay(1000)
//        stateFlow.update{
//            it+1
//        }
//        delay(1000)
//        stateFlow.update{
//            3
//        }
//
//
//
//        //collect &collectLatest
//        // emit & try emit
//


    }

}