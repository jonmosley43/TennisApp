package com.example.tennisapp

class Tennis {
    private var p1Score = 0
    private var p2Score = 0
    private var p1Games = 0
    private var p2Games = 0
    private var winner = ""
    private var won = false

    fun p1() {
        p1Score++
        if (p1Score > 3 && p1Score - p2Score > 1) {
            p1Games++
            if (p1Games > 3 && p1Games - p2Games > 1) {
                winner = "Player 1 won"
                won = true
                p1Score = 0
                p2Score = 0
            } else {
                p1Score = 0
                p2Score = 0
            }
        } else if (p1Score > 3 && p1Score == p2Score) {
            p1Score--
            p2Score--
        }
    }

    fun p2() {
        p2Score++
        if (p2Score > 3 && p2Score - p1Score > 1) {
            p2Games++
            if (p2Games > 3 && p2Games - p1Games > 1) {
                winner = "Player 2 won"
                won = true
                p1Score = 0
                p2Score = 0
            } else {
                p1Score = 0
                p2Score = 0
            }
        } else if (p2Score > 3 && p2Score == p1Score) {
            p1Score--
            p2Score--
        }
    }

    fun getp1Score(): String {
        if (p1Score == 0) {
            return "0"
        } else if (p1Score == 1) {
            return "15"
        } else if (p1Score == 2) {
            return "30"
        } else if (p1Score == 3) {
            return "40"
        } else {
            return "AD"
        }
    }

    fun getp2Score(): String {
        if (p2Score == 0) {
            return "0"
        } else if (p2Score == 1) {
            return "15"
        } else if (p2Score == 2) {
            return "30"
        } else if (p2Score == 3) {
            return "40"
        } else {
            return "AD"
        }
    }

    fun getp1Games(): String {
        return p1Games.toString()
    }

    fun getp2Games(): String {
        return p2Games.toString()
    }

    fun getWinner(): String {
        return winner
    }

    fun getWon(): Boolean {
        return won
    }
}