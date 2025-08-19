(ns dia.core
  (:gen-class)
  (:require [clojure.data.xml :as xml]))

(defn -main
  "I don't do a whole lot ... yet."
  [& args]

  (spit "box.svg"
        (xml/indent-str
         (xml/element "svg" {:xmlns "http://www.w3.org/2000/svg"
                             :viewbox "0 0 500 500"}
                      (xml/element "g" {}
                                   (xml/element "rect" {:x "50"
                                                        :y "50"
                                                        :width "100"
                                                        :height "100"
                                                        :style "fill: rgb(216, 216, 216); stroke: rgb(0, 0, 0);"})

                                   (xml/element "text"
                                                {:style "white-space: pre; fill: rgb(51, 51, 51); font-family: Arial, sans-serif; font-size: 28px;"
                                                 :x "70"
                                                 :y "75"}
                                                "Hi"))))))
