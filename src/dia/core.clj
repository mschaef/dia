(ns dia.core
  (:gen-class)
  (:require [clojure.data.xml :as xml]))

(defn- diagram [w h & content]
  (xml/element "svg" {:xmlns "http://www.w3.org/2000/svg"
                      :viewbox (str "0 0 " w " " h)}
               content))

(defn- group [& contents]
  (xml/element "g" {} contents))

(defn- box [x y w h]
  (xml/element "rect" {:x x
                       :y y
                       :width w
                       :height h
                       :style "fill: rgb(216, 216, 216); stroke: rgb(0, 0, 0);"}))

(defn- text [x y content]
  (xml/element "text"
               {:style "white-space: pre; fill: rgb(51, 51, 51); font-family: Arial, sans-serif; font-size: 28px;"
                :text-anchor "middle"
                :x x
                :y y}
               content))

(defn- labeled-box [x y w h label]
  (group
   (box x y w h)
   (text (+ x (/ w 2))
         (+ y (/ h 2))
         label)))

(defn -main
  "I don't do a whole lot ... yet."
  [& args]

  (spit "box.svg"
        (xml/indent-str
         (diagram 500 500
                  (labeled-box 50 50 100 100 "Hi")))))
