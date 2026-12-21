(ns Practice.poker-test
  (:require [Practice.poker :refer :all]))

(def high-seven ["2H" "3S" "4C" "5C" "7D"])
(def pair-hand ["2H" "2S" "4C" "5C" "7D"])
(def two-pairs-hand ["2H" "2S" "4C" "4D" "7D"])
(def three-of-a-kind-hand ["2H" "2S" "2C" "4D" "7D"])
(def four-of-a-kind-hand ["2H" "2S" "2C" "2D" "7D"])
(def straight-hand ["2H" "3S" "6C" "5D" "4D"])
(def low-ace-straight-hand ["2H" "3S" "4C" "5D" "AD"])
(def high-ace-straight-hand ["TH" "AS" "QC" "KD" "JD"])
(def flush-hand ["2H" "4H" "5H" "9H" "7H"])
(def full-house-hand ["2H" "5D" "2D" "2C" "5S"])
(def straight-flush-hand ["2H" "3H" "6H" "5H" "4H"])
(def low-ace-straight-flush-hand ["2D" "3D" "4D" "5D" "AD"])
(def high-ace-straight-flush-hand ["TS" "AS" "QS" "KS" "JS"])

(= "C" (suit "2C"))
(= "S" (suit "TS"))
(= "D" (suit "AD"))
(= "H" (suit "JH"))
(= "S" (suit "9S"))

(= 2 (rank "2C"))
(= 10 (rank "TS"))
(= 14 (rank "AD"))
(= 11 (rank "JH"))
(= 12 (rank "QH"))
(= 13 (rank "KC"))

(pair? pair-hand)
; Expected: false
(pair? two-pairs-hand)

(three-of-a-kind? three-of-a-kind-hand)
; Expected: false
(three-of-a-kind? full-house-hand)

(four-of-a-kind? four-of-a-kind-hand)
; Expected: false
(four-of-a-kind? three-of-a-kind-hand)

(flush? flush-hand)
; Expected: false
(flush? straight-flush-hand)

(full-house? full-house-hand)
; Expected: false
(full-house? three-of-a-kind-hand)

(two-pairs? two-pairs-hand)
; Expected: false
(two-pairs? full-house-hand)

(straight? straight-hand)
(straight? low-ace-straight-hand)
(straight? high-ace-straight-hand)
; Expected: false
(straight? pair-hand)

(straight-flush? straight-flush-hand)
(straight-flush? low-ace-straight-flush-hand)
(straight-flush? high-ace-straight-flush-hand)
; Expected: false
(straight-flush? flush-hand)

(= 0 (value high-seven))
(= 1 (value pair-hand))
(= 2 (value two-pairs-hand))
(= 3 (value three-of-a-kind-hand))
(= 4 (value straight-hand))
(= 5 (value flush-hand))
(= 6 (value full-house-hand))
(= 7 (value four-of-a-kind-hand))
(= 8 (value straight-flush-hand))

(= '(6 5 4 3 2) (kickers straight-hand))
(= '(14 5 7) (kickers ["5H" "AD" "5C" "7D" "AS"]))
(= '(2 5) (kickers full-house-hand))
(= '(2 7) (kickers four-of-a-kind-hand))
(= '(2 7 5 4) (kickers pair-hand))
(= '(5 4 3 2 1) (kickers low-ace-straight-hand))

(higher-kicker? '(8 7 3) '(8 5 9))
; Expected: false
(higher-kicker? '(8 5 9) '(8 7 3))
; Expected: false
(higher-kicker? '(8 5 9) '(8 5 9))

(beats? flush-hand pair-hand)
(beats? ["2H" "2S" "4C" "5C" "8D"] pair-hand)
; Expected: nil
(beats? pair-hand flush-hand)
; Expected: nil
(beats? pair-hand pair-hand)

(nil? (winning-hand))
(= pair-hand (winning-hand pair-hand))
(= flush-hand (winning-hand pair-hand flush-hand))
(= two-pairs-hand (winning-hand pair-hand high-seven two-pairs-hand))
(= [pair-hand pair-hand] (winning-hand pair-hand pair-hand))