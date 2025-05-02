/**
 * @typedef {(this: HTMLElement, ev: Event) => any} Listener
 * @typedef {{
 *    children?: Iterable<Node>,
 * } & {
 *    [K in keyof HTMLElementEventMap]?: Listener
 * }} HTMLProp
 */

/**
 * @param {string} name 
 * @param {HTMLProp} prop 
 * @returns {HTMLElement}
 */
function element(name, prop = {}){

      if( !element["cache"] ){
            element["cache"] = new Map();
      }

      /**
       * @type {HTMLElement}
       */
      let el;

      if( element["cache"].has(name) ){
            el = element["cache"].get(name).cloneNode();
      }else{
            el = document.createElement(name);
            element["cache"].set(name, el);
      }
      
      for (const [key, value] of Object.entries(prop)) {
            if( key == "children" ){
                  el.append(...prop.children);
            }else if( typeof value == "function" ){
                  el.addEventListener(key,value);
            }else{
                  el.setAttribute(key, /**@type {string}*/(value));
            }
      }

      return el;
}

/**
 * 
 * @param {HTMLProp} prop 
 * @returns {HTMLDivElement}
 */
const div = prop => /**@type {HTMLDivElement}*/(element('div', prop));
/**
 * 
 * @param {HTMLProp} prop 
 * @returns {HTMLSpanElement}
 */
const span = prop => /**@type {HTMLSpanElement}*/(element('span', prop));
/**
 * @param {HTMLProp} prop 
 * @returns {HTMLButtonElement}
 */
const button = prop => /**@type {HTMLButtonElement}*/(element('button', prop));
/**
 * @param {string} str 
 * @returns {Text}
 */
const text = str => document.createTextNode(str);


