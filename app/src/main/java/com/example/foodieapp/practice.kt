package com.example.foodieapp

interface Shape {
    fun calculateArea(): Double
}

class Circle(val radius: Double) : Shape {
    override fun calculateArea() = Math.PI * radius * radius
}

class Square(val side: Double) : Shape {
    override fun calculateArea() = side * side
}

// Naya shape add karna hai? Bas NAYI class banao, purani kisi ko touch mat karo
class Triangle(val base: Double, val height: Double) : Shape {
    override fun calculateArea() = 0.5 * base * height
}

class AreaCalculator {
    fun calculateArea(shape: Shape): Double {
        return shape.calculateArea()   // ye function KABHI edit nahi karna parega
    }
}
//class NotificationSender {
//    fun send(type: String, message: String) {
//        if (type == "email") {
//            println("Sending email: $message")
//        } else if (type == "sms") {
//            println("Sending SMS: $message")
//        }
//    }
//}
//is per open closed principle lagaen gy
interface Notification{
    fun send(message:String)
}
class EmailNotification:Notification{
    override fun send(message: String) {
        println("Sending email: $message")
    }
}

class SMSNotification:Notification{
    override fun send(message: String) {
        println("Sending SMS: $message")
    }
}

class NotificationSender(private val notification: Notification){
    fun sendNotification(message:String){
        notification.send(message)
    }

}
interface Printing{
    fun print(){
        println("Printing")
    }
}
interface Scaning{
    fun scan()
}
interface fax{
    fun fax()
}
class BasicPrinter:Printing{
    override fun print() {
        super.print()
    }

}
fun main(){

    val notifyer=NotificationSender(EmailNotification())
    notifyer.sendNotification("Hello")
}