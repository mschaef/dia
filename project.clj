(defproject dia "0.1.0-SNAPSHOT"
  :description "Experimental "
  :url "https://mschaef.com"

  :license {:name "Eclipse Public License"
            :url "http://www.eclipse.org/legal/epl-v10.html"}

  :dependencies [[org.clojure/clojure "1.12.1"]
                 [org.clojure/data.xml "0.0.8"]]

  :plugins [[lein-tar "3.3.0"]
            [dev.weavejester/lein-cljfmt "0.13.0"]]
  :cljfmt {:load-config-file? true}

  :main ^:skip-aot dia.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all
                       :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}}

  :deploy-repositories [["releases" {:url "https://repo.clojars.org"}]])


