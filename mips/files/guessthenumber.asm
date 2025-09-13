# Number guessing (#1)
# Generates a random number and prompts the user to guess it. Tells the user if their guess was too high / too low. Program ends once user guesses the number correctly
# 
# @author Kyle Li
# @version 11/22/23
.data
.data
	prompt: .asciiz "Guess my number between 1-1000! Enter a guess: \n"
	high: .asciiz "Too high! Try again: \n"
	low: .asciiz "Too low! Try again: \n"
	youwin: .asciiz "Good job! You got my number!"
.text 0x00400000
.globl main
main:
	# generating random number between 1 and 1000
	li $a1, 1000
    	li $v0, 42
    	syscall

    	# move number to different location
    	move $t0, $a0
    	
    	# print prompt
	la $a0, prompt
	li $v0, 4
	syscall
    	
guessing:
	# read guess
	li $v0, 5
	syscall
	
	# checks for the accuracy of the guess; tells the user if their guess was too high / low
	bgt $v0, $t0, toohigh
	blt $v0, $t0, toolow
	
	# if this point is reached, the user has guessed the correct answer. Congratulate them and terminate program
	la $a0, youwin
	li $v0, 4
	syscall
	li $v0, 10
	syscall
	
toohigh:
	# tells user that their guess was too high, prompts them to try again
	la $a0, high
	li $v0, 4
	syscall
	j guessing
	
toolow:
	# tells user that their guess was too low, prompts them to try again
	la $a0, low
	li $v0, 4
	syscall
	j guessing
	
	

	
	
	
	
