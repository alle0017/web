/**
 * @typedef {(this: HTMLElement, ev: Event) => any} Listener
 * @typedef {{
 *    children?: Iterable<Node>,
 *    class?: string
 *    id?: string,
 *    style?: string,
 *    title?: string,
 *    alt?: string
 *    draggable?: 'true'|'false'
 * } & {
 *    [K in keyof HTMLElementEventMap]?: Listener
 * }} HTMLProp
 */

export const element = (() => {
      const cache = new Map();
      /**
       * @param {string} name 
       * @param {HTMLProp} prop 
       * @returns {HTMLElement}
       */
      return (name, prop = {}) => {

            /**
             * @type {HTMLElement}
             */
            let el;

            if( cache.has(name) ){
                  el =cache.get(name).cloneNode();

                  for (const key of el.attributes){
                        el.setAttribute(key.name,"");
                  }
            }else{
                  el = document.createElement(name);
                 cache.set(name, el);
            }
            
            for (const [key, value] of Object.entries(prop)) {
                  if( key === "children" ){
                        el.append(...prop.children);
                  }else if( typeof value === "function" ){
                        el.addEventListener(key,value);
                  }else if( key === 'class' ) {
                        el.classList.add(.../**@type {string}*/(value).split(" "))
                  }else if( key === 'id' ) {
                        el.id = /**@type {string}*/(value);
                  }else {
                        el.setAttribute(key, /**@type {string}*/(value));
                  }
            }

            return el;
      }
})()

/**
 * 
 * @param {HTMLProp} prop 
 * @returns {HTMLDivElement}
 */
export const div = prop => /**@type {HTMLDivElement}*/(element('div', prop));
/**
 * 
 * @param {HTMLProp} prop 
 * @returns {HTMLSpanElement}
 */
export const span = prop => /**@type {HTMLSpanElement}*/(element('span', prop));
/**
 * @param {HTMLProp & {type: string}} prop 
 * @returns {HTMLButtonElement}
 */
export const button = prop => /**@type {HTMLButtonElement}*/(element('button', prop));
/**
 * @param {HTMLProp & { src: string, width?: number, height?: number }} prop 
 * @returns {HTMLImageElement}
 */
export const img = prop => { 
      return /**@type {HTMLImageElement}*/(element('img', prop));
};
/**
 * @param {string} str 
 * @returns {Text}
 */
export const text = str => document.createTextNode(str);


