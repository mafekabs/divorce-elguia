package za.co.mafeka.divorceelguia

import spock.lang.Rollup
import spock.lang.Specification

class StackSpec extends Specification {

    def "push an item onto the stack"() {
        given: "a new stack and element"
        def stack = new Stack();
        def elem1 = "push me 1"
        def elem2 = "push me 2"

        when: "an element is pushed onto the stack"
        stack.push(elem1)
        stack.push(elem2)

        then: "verify the element was pushed and the stack is not empty"
        !stack.empty()
        stack.size() == 2
        stack.peek() == elem2
        stack.remove(elem2)
        stack.peek() == elem1
    }

    def "throw exception for empty stack"() {
        given: "a new stack"
        def stack = new Stack()

        when: "try getting an element from the empty stack"
        stack.pop()

        then: "verify the an exception is thrown and that the stack is empty"
        def ex = thrown(EmptyStackException)
        stack.isEmpty()
    }

    @Rollup
    def "get maximum of 2 numbers"(int num1, num2, int result) {
        expect:
        Math.max(num1, num2) == result

        where:
        num1| num2| result
        1   | 3   | 3
        7   | 4   | 7
        0   | 0   | 0

    }
}
